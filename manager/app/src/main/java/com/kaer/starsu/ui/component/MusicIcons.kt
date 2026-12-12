@file:Suppress("UNUSED_PARAMETER", "UnusedReceiverParameter")

package com.kaer.starsu.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.materialIcon
import androidx.compose.material.icons.materialPath
import androidx.compose.ui.graphics.vector.ImageVector

// Local definitions for the music icons that are missing from
// material-icons-core and from libs/material-icons-custom.jar.
// (Adding material-icons-extended instead causes duplicate-class
// errors against the custom jar, which is a subset of extended.)

val Icons.Filled.MusicNote: ImageVector
    get() {
        if (musicNoteIcon != null) {
            return musicNoteIcon!!
        }
        musicNoteIcon = materialIcon(name = "Filled.MusicNote") {
            materialPath {
                moveTo(12.0f, 3.0f)
                verticalLineToRelative(10.55f)
                curveToRelative(-0.59f, -0.34f, -1.27f, -0.55f, -2.0f, -0.55f)
                curveToRelative(-2.21f, 0.0f, -4.0f, 1.79f, -4.0f, 4.0f)
                reflectiveCurveToRelative(1.79f, 4.0f, 4.0f, 4.0f)
                reflectiveCurveToRelative(4.0f, -1.79f, 4.0f, -4.0f)
                verticalLineTo(7.0f)
                horizontalLineToRelative(4.0f)
                verticalLineTo(3.0f)
                horizontalLineToRelative(-6.0f)
                close()
            }
        }
        return musicNoteIcon!!
    }

val Icons.Outlined.MusicNote: ImageVector
    get() = Icons.Filled.MusicNote

val Icons.Rounded.MusicNote: ImageVector
    get() = Icons.Filled.MusicNote

val Icons.Filled.Pause: ImageVector
    get() {
        if (pauseIcon != null) {
            return pauseIcon!!
        }
        pauseIcon = materialIcon(name = "Filled.Pause") {
            materialPath {
                moveTo(6.0f, 19.0f)
                horizontalLineToRelative(4.0f)
                verticalLineTo(5.0f)
                horizontalLineTo(6.0f)
                verticalLineToRelative(14.0f)
                close()
                moveToRelative(8.0f, -14.0f)
                verticalLineToRelative(14.0f)
                horizontalLineToRelative(4.0f)
                verticalLineTo(5.0f)
                horizontalLineToRelative(-4.0f)
                close()
            }
        }
        return pauseIcon!!
    }

val Icons.Filled.SkipNext: ImageVector
    get() {
        if (skipNextIcon != null) {
            return skipNextIcon!!
        }
        skipNextIcon = materialIcon(name = "Filled.SkipNext") {
            materialPath {
                moveTo(6.0f, 18.0f)
                lineToRelative(8.5f, -6.0f)
                lineTo(6.0f, 6.0f)
                verticalLineToRelative(12.0f)
                close()
                moveTo(16.0f, 6.0f)
                verticalLineToRelative(12.0f)
                horizontalLineToRelative(2.0f)
                verticalLineTo(6.0f)
                horizontalLineToRelative(-2.0f)
                close()
            }
        }
        return skipNextIcon!!
    }

val Icons.Filled.SkipPrevious: ImageVector
    get() {
        if (skipPreviousIcon != null) {
            return skipPreviousIcon!!
        }
        skipPreviousIcon = materialIcon(name = "Filled.SkipPrevious") {
            materialPath {
                moveTo(6.0f, 6.0f)
                horizontalLineToRelative(2.0f)
                verticalLineToRelative(12.0f)
                horizontalLineTo(6.0f)
                verticalLineTo(6.0f)
                close()
                moveToRelative(3.5f, 6.0f)
                lineToRelative(8.5f, 6.0f)
                verticalLineTo(6.0f)
                lineToRelative(-8.5f, 6.0f)
                close()
            }
        }
        return skipPreviousIcon!!
    }

private var musicNoteIcon: ImageVector? = null
private var pauseIcon: ImageVector? = null
private var skipNextIcon: ImageVector? = null
private var skipPreviousIcon: ImageVector? = null
