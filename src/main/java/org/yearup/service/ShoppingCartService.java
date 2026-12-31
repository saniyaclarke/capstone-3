package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.*;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getCartByUserId(int userId)
    {
      ShoppingCart cart = new ShoppingCart();

        List<CartItem> items = shoppingCartRepository.findByUserId(userId);

        for(CartItem item : items){
            Product product = productService.getById(item.getProductId());
            if(product != null ){
                ShoppingCartItem cartItem = new ShoppingCartItem();
                cartItem.setProduct(product);
                cartItem.setQuantity(item.getQuantity());
                cart.getItems().put(item.getProductId(), cartItem);

            }
        }

//        // load the user's cart rows, look up each product, and build the ShoppingCart
       return cart ;
    }

public void addProductToCart(int userId, int productId){
        CartItem existing = shoppingCartRepository.findByUserIdAndProductId(userId, productId);

        CartItem item = new CartItem();
        if(existing == null){
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);
            shoppingCartRepository.save(item);
        }
        else {
            existing.setQuantity(existing.getQuantity() + 1);
            shoppingCartRepository.save(existing);

        }

}

    // add additional methods here
}
