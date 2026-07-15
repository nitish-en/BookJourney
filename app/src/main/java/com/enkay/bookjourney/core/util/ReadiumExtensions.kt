package com.enkay.bookjourney.core.util

import org.readium.r2.shared.publication.LocalizedString
import org.readium.r2.shared.publication.Contributor

/**
 * Safely extract a readable string from Readium LocalizedString
 */
fun LocalizedString?.localizedOrNull(): String? {
    return this?.toString()
}

/**
 * Convert Readium Contributor → simple name string
 */
fun Contributor.toName(): String {
    return this.name
}

/**
 * Convert list of contributors → list of names
 */
fun List<Contributor>?.toNames(): List<String> {
    return this?.map { it.name } ?: emptyList()
}

/**
 * Safe join helper for UI / Room storage
 */
fun List<String>?.joinNames(): String {
    return this?.joinToString(", ") ?: ""
}