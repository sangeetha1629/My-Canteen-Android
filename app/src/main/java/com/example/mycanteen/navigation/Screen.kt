package com.example.mycanteen.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Welcome : Screen("welcome")
    object RoleSelection : Screen("role_selection")
    object CustomerLogin : Screen("customer_login")
    object CustomerRegister : Screen("customer_register")
    object OwnerLogin : Screen("owner_login")


    object CustomerHome : Screen("customer_home")
    object FoodDetails : Screen("food_details/{foodId}") {
        fun createRoute(foodId: String) = "food_details/$foodId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object CustomerOrders : Screen("customer_orders")
    object CustomerProfile : Screen("customer_profile")


    object OwnerDashboard : Screen("owner_dashboard")
    object OwnerFoodManagement : Screen("owner_food_management")
    object OwnerAddEditFood : Screen("owner_add_edit_food?foodId={foodId}") {
        fun createRoute(foodId: String? = null): String {
            return if (foodId != null) "owner_add_edit_food?foodId=$foodId" else "owner_add_edit_food"
        }
    }
    object OwnerOrders : Screen("owner_orders")
    object OwnerOrderDetails : Screen("owner_order_details/{orderId}") {
        fun createRoute(orderId: String) = "owner_order_details/$orderId"
    }
    object OwnerProfile : Screen("owner_profile")
}