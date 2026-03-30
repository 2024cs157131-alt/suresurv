package com.earn.surveys.MobiEarn.presentation.screens.welcomeSlides

import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import com.earn.surveys.MobiEarn.presentation.composables.components.SliderItemCard
import com.earn.surveys.MobiEarn.presentation.screens.navigation.NavigationRoutes
import kotlinx.coroutines.delay
import kotlinx.coroutines.yield

@OptIn(ExperimentalPagerApi::class)
@Composable
fun SlideScreen(
    navController: NavController,
) {
    val slideData = listOf(
        Content.FirstSlider, Content.SecondSlider, Content.ThirdSlider
    )
    val pagerState = rememberPagerState(
        pageCount = slideData.size, initialOffscreenLimit = 1
    )

    LaunchedEffect(Unit) {
        while (true) {
            yield()
            delay(2000)
            pagerState.animateScrollToPage(
                page = (pagerState.currentPage + 1) % (pagerState.pageCount),
                animationSpec = tween(1500)
            )
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.surface),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) { page ->
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val slide = slideData[page]
                    SliderItemCard(
                        image = slide.slideImage,
                        headerText = slide.headerText,
                        subText = slide.subHeaderText
                    )
                }
            }
            Row(modifier = Modifier.padding(start = 50.dp, top = 0.dp, end = 50.dp)) {
                Button(onClick = {
                    navController.navigate(NavigationRoutes.Auth.navigationRoute)
                }, modifier = Modifier.fillMaxWidth(), content = {
                    Text(
                        text = "Get Started",
                        modifier = Modifier.padding(3.dp),
                        color = MaterialTheme.colorScheme.surface
                    )
                })
            }
            PagerIndicator(page = pagerState.currentPage)
        }
    }


}

