package com.wazny.app.domain.model

enum class Category(
    val nameAr: String,
    val icon: String,
    val colorHex: String
) {
    FOOD("أكل وشرب", "restaurant", "#FF6B6B"),
    TRANSPORT("مواصلات", "directions_car", "#4ECDC4"),
    SHOPPING("تسوق", "shopping_bag", "#A855F7"),
    HEALTH("صحة", "local_hospital", "#22C55E"),
    BILLS("فواتير", "receipt_long", "#F59E0B"),
    ENTERTAINMENT("ترفيه", "sports_esports", "#3B82F6"),
    EDUCATION("تعليم", "school", "#EC4899"),
    SAVINGS("مدخرات", "savings", "#10B981"),
    OTHER("تاني", "more_horiz", "#6B7280");
}
