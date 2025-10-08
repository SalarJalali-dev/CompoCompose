package ir.salarjalali.compo_compose

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import ir.salarjalali.compo_compose.theme.Black
import ir.salarjalali.compo_compose.theme.Blue
import ir.salarjalali.compo_compose.theme.Gray
import ir.salarjalali.compo_compose.theme.White
import ir.salarjalali.compo_compose.model.CompoMenuItem


@SuppressLint("RememberReturnType")
@Composable
fun CompoBottomNav(
    modifier: Modifier = Modifier,
    menu: List<CompoMenuItem>,
    selectedItemIndex: Int,
    backGroundColor: Color = White,
    height: Dp = 80.dp,
    shadowSize: Dp = 16.dp,
    iconSize: Dp = 20.dp,
    iconColor: Color = Gray,
    selectedIconColor: Color = Black,
    fillIconWhenSelected: Boolean = true,
    selectedItemIconSize: Dp = 20.dp,
    selectedItemHaveBackground: Boolean = false,
    selectedItemBackgroundColor: Color = Blue,
    selectedItemBackgroundRadius: Dp = 12.dp,
    selectedItemBackgroundPadding: Dp = 8.dp,
    selectedItemIconHaveBackground: Boolean = false,
    selectedItemIconBackgroundColor: Color = Blue,
    selectedItemIconBackgroundRadius: Dp = 12.dp,
    selectedItemIconBackgroundPadding: Dp = 8.dp,
    gap: Dp = 2.dp,
    textSize: TextUnit = 12.sp,
    isSelectedItemsTextBold: Boolean = false,
    textColor: Color = Gray,
    selectedTextColor: Color = Black,
    labelVisibility: LabelVisibility = LabelVisibility.ALL,
    orientation: Orientation = Orientation.VERTICAL,
    onItemClicked: (Int) -> Unit
) {
    var selectedIndex by remember {
        mutableIntStateOf(selectedItemIndex)
    }
    val selectedTextSize = (textSize.value + 1).sp

    Card(
        modifier = modifier
            .height(height)
            .fillMaxSize()
            .shadow(shadowSize, ambientColor = Color.Black, spotColor = Color.Black)
            .background(backGroundColor),
        colors = CardDefaults.cardColors(containerColor = backGroundColor)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            menu.forEachIndexed { index, menuItem ->
                menuItem.isSelected = index == selectedIndex
                when (orientation) {
                    Orientation.HORIZONTAL -> {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(selectedItemBackgroundRadius))
                                .background(if (menuItem.isSelected) if (selectedItemHaveBackground) selectedItemBackgroundColor else Color.Transparent else Color.Transparent)
                                .padding(end = selectedItemBackgroundPadding + selectedItemIconBackgroundPadding)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    selectedIndex = index
                                    onItemClicked(index)
                                },
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(selectedItemIconBackgroundRadius))
                                    .background(if (menuItem.isSelected) if (selectedItemIconHaveBackground) selectedItemIconBackgroundColor else Color.Transparent else Color.Transparent)
                                    .padding(selectedItemIconBackgroundPadding)
                            ) {
                                Icon(
                                    modifier = Modifier
                                        .size(if (menuItem.isSelected) selectedItemIconSize else iconSize),
                                    painter = painterResource(
                                        id = if (menuItem.isSelected) {
                                            if (fillIconWhenSelected) {
                                                menuItem.selectedIcon ?: run { menuItem.icon }
                                            } else {
                                                menuItem.icon
                                            }


                                        } else {
                                            menuItem.icon
                                        }
                                    ),
                                    contentDescription = menuItem.label,
                                    tint = if (menuItem.isSelected) selectedIconColor else iconColor
                                )
                            }
                            Spacer(modifier = Modifier.width(if (selectedItemIconHaveBackground) gap else if (gap >= 2.dp) gap - 2.dp else gap))

                            Text(
                                style = TextStyle(
                                    fontSize = if (menuItem.isSelected && isSelectedItemsTextBold) selectedTextSize else textSize,
                                    fontWeight = if (menuItem.isSelected && isSelectedItemsTextBold) FontWeight.SemiBold else FontWeight.W400,
                                    color = if (menuItem.isSelected) selectedTextColor else textColor,
                                    lineHeight = textSize
                                ), text = when (labelVisibility) {
                                    LabelVisibility.NON -> {
                                        ""
                                    }

                                    LabelVisibility.ALL -> {
                                        if (menuItem.isSelected) menuItem.label else ""
                                    }

                                    LabelVisibility.SELECTED -> {
                                        if (menuItem.isSelected) menuItem.label else ""
                                    }

                                }
                            )

                        }
                    }

                    Orientation.VERTICAL -> {
                        Column(
                            modifier = Modifier
                                .clip(RoundedCornerShape(selectedItemBackgroundRadius))
                                .background(if (menuItem.isSelected) if (selectedItemHaveBackground) selectedItemBackgroundColor else Color.Transparent else Color.Transparent)
                                .padding(selectedItemBackgroundPadding)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    selectedIndex = index
                                    onItemClicked(index)
                                },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(selectedItemIconBackgroundRadius))
                                    .background(if (menuItem.isSelected) if (selectedItemIconHaveBackground) selectedItemIconBackgroundColor else Color.Transparent else Color.Transparent)
                                    .padding(selectedItemIconBackgroundPadding)
                            ) {
                                Icon(
                                    modifier = Modifier
                                        .size(if (menuItem.isSelected) selectedItemIconSize else iconSize),
                                    painter = painterResource(
                                        id = if (menuItem.isSelected) {
                                            if (fillIconWhenSelected) {
                                                menuItem.selectedIcon ?: run { menuItem.icon }
                                            } else {
                                                menuItem.icon
                                            }


                                        } else {
                                            menuItem.icon
                                        }
                                    ),
                                    contentDescription = menuItem.label,
                                    tint = if (menuItem.isSelected) selectedIconColor else iconColor
                                )
                            }
                            Spacer(modifier = Modifier.height(if (selectedItemIconHaveBackground) gap else if (gap >= 2.dp) gap - 2.dp else gap))

                            Text(
                                style = TextStyle(
                                    fontSize = if (menuItem.isSelected && isSelectedItemsTextBold) selectedTextSize else textSize,
                                    fontWeight = if (menuItem.isSelected && isSelectedItemsTextBold) FontWeight.SemiBold else FontWeight.W400,
                                    color = if (menuItem.isSelected) selectedTextColor else textColor,
                                    lineHeight = textSize
                                ), text = when (labelVisibility) {
                                    LabelVisibility.NON -> {
                                        ""
                                    }

                                    LabelVisibility.ALL -> {
                                        menuItem.label
                                    }

                                    LabelVisibility.SELECTED -> {
                                        if (menuItem.isSelected) menuItem.label else ""
                                    }

                                }
                            )

                        }
                    }
                }

            }


        }
    }
}

enum class LabelVisibility {
    NON, ALL, SELECTED
}

enum class Orientation {
    HORIZONTAL, VERTICAL
}


