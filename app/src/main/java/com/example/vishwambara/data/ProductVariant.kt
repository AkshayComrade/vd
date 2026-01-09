package com.example.vishwambara.data

sealed class ProductVariant {
    data class MilkVariant(val quantityOptions: List<String>, val qualityTags: List<String>) : ProductVariant()
    data class CurdVariant(val quantityOptions: List<String>) : ProductVariant()
    data class PaneerVariant(val types: List<String>, val quantityOptions: List<String>) : ProductVariant()
    data class ButterVariant(val quantityOptions: List<String>) : ProductVariant()
    data class SpicesVariant(val quantityOptions: List<String>) : ProductVariant()
}
