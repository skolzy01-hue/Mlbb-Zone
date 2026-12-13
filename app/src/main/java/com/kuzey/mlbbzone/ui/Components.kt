package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.kuzey.mlbbzone.data.HeroRole
import com.kuzey.mlbbzone.ui.theme.roleColor

/** Ekranın üst başlığı: büyük başlık + isteğe bağlı alt yazı. */
@Composable
fun ScreenHeader(title: String, subtitle: String? = null) {
    Column(Modifier.padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 8.dp)) {
        Text(
            title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.ExtraBold
        )
        if (subtitle != null) {
            Text(
                subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** Küçük, yuvarlak filtre çipi. Ekranlar arasında ortak kullanılır. */
@Composable
fun PillChip(label: String, selected: Boolean, onClick: () -> Unit, accent: Color? = null) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                label,
                style = MaterialTheme.typography.labelMedium,
                color = if (!selected && accent != null) accent else Color.Unspecified
            )
        },
        modifier = Modifier.height(30.dp),
        shape = RoundedCornerShape(50),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
        )
    )
}

/** Başlıklı, yuvarlak köşeli bilgi kutusu. */
@Composable
fun SectionCard(title: String, body: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

/** Rol adını rolün renginde küçük bir etiket olarak gösterir. */
@Composable
fun RolePill(role: HeroRole) {
    val tint = roleColor(role)
    Text(
        role.label,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        color = tint,
        modifier = Modifier
            .background(tint.copy(alpha = 0.16f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

/**
 * Kahraman/item görseli. Resim yoksa düz renkli zeminde baş harf gösterir.
 * Gradyan ve ayrı clip kullanılmaz: kaydırmada kasmaya yol açıyordu.
 */
@Composable
fun Artwork(
    imageUrl: String?,
    name: String,
    tint: Color,
    dimen: Dp,
    shape: Shape
) {
    val brush = remember(tint) {
        Brush.linearGradient(listOf(tint.copy(alpha = 0.7f), tint.copy(alpha = 0.25f)))
    }
    Box(
        modifier = Modifier
            .size(dimen)
            .background(brush, shape),
        contentAlignment = Alignment.Center
    ) {
        // Baş harf her zaman altta durur; görsel yüklenirse üstüne biner, yüklenmezse harf görünür.
        Text(
            name.firstOrNull()?.toString() ?: "?",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        if (imageUrl != null) {
            AsyncImage(
                model = imageUrl,
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().clip(shape)
            )
        }
    }
}

/** Etrafında mor halka olan yuvarlak görsel. Liste ve ızgara kartlarında kullanılır. */
@Composable
fun RingAvatar(
    imageUrl: String?,
    name: String,
    tint: Color,
    dimen: Dp
) {
    Box(
        modifier = Modifier
            .size(dimen + 6.dp)
            .background(MaterialTheme.colorScheme.primary, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Artwork(
            imageUrl = imageUrl,
            name = name,
            tint = tint,
            dimen = dimen,
            shape = CircleShape
        )
    }
}
