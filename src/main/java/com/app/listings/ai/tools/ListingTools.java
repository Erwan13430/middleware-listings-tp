package com.app.listings.ai.tools;

import com.app.listings.application.service.ListingService;
import com.app.listings.application.service.UserService;
import com.app.listings.domain.Category;
import com.app.listings.domain.entity.Listing;
import com.app.listings.domain.exception.ResourceNotFoundException;
import com.app.listings.web.dto.ListingRequestDto;
import com.app.listings.web.dto.ListingResponseDto;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ListingTools {

    private final ListingService listingService;
    private final UserService userService;

    public ListingTools(ListingService listingService, UserService userService) {
        this.listingService = listingService;
        this.userService = userService;
    }

    @Tool(name = "get_listing", description = "Look up one listing by its id.")
    public ListingResponseDto getListing(
            @ToolParam(description = "The id of the listing to look up") Long id
    ) {
        return ListingResponseDto.from(listingService.findById(id, currentUserId()));
    }

    @Tool(name = "list_listings", description = "List visible listings, optionally filtered by category and/or a maximum price.")
    public List<ListingResponseDto> listListings(
            @ToolParam(required = false, description = "Filter by category") String category,
            @ToolParam(required = false, description = "Only return listings priced at or under this amount") BigDecimal maxPrice) {
        Category categoryValue = (category == null) ? null : Category.valueOf(category);
        return listingService
                .list(categoryValue, maxPrice, currentUserId(), Pageable.unpaged())
                .map(ListingResponseDto::from)
                .getContent();
    }

    private Long currentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userService.findByEmail(authentication.getName()).getId();
    }

    @Tool(name = "change_listing_price", description = "Change the visible listings")
    public String changeListingPrice(
            @ToolParam(description = "The id of the listing to update") Long id,
            @ToolParam(description = "The new price, must be greater than 0") BigDecimal newPrice) {
        if (newPrice == null || newPrice.signum() <= 0) {
            throw AiErrorMapper.invalidArgument("newPrice must be greater than 0");
        }
        Long requester = currentUserId();
        try {
            Listing listing = listingService.findById(id, requester);
            ListingRequestDto dto = new ListingRequestDto()
                    .withTitle(listing.getTitle())
                    .withDescription(listing.getDescription())
                    .withPrice(newPrice)
                    .withCategory(listing.getCategory());
            listingService.update(id, requester, dto);
            return "OK new price " + newPrice;
        } catch (ResourceNotFoundException | AccessDeniedException e) {
            throw AiErrorMapper.toToolError(e);
        }
    }

}