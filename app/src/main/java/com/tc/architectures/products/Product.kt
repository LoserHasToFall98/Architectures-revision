package com.tc.architectures.products

/**
 * {
 * "id": 0,
 * "title": "string",
 * "price": 0.1,
 * "description": "string",
 * "category": "string",
 * "image": "http://example.com"
 * }
 * ]
 */
data class Product(
    val id  : Int,
    val title : String,
    val description : String,
    val category : String,
    val image : String
)
