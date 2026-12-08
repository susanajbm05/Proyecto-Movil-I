package com.example.dummyjsonapp.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.R
import com.example.dummyjsonapp.ui.theme.CardBorder
import com.example.dummyjsonapp.ui.theme.CreamBackground
import com.example.dummyjsonapp.ui.theme.GoldAccent

data class BeautyProductReview(
    val author: String,
    val rating: Int,
    val comment: String
)

data class BeautyProductItem(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val price: Double,
    @DrawableRes val imageRes: Int,
    val reviews: List<BeautyProductReview> = emptyList()
)

internal val beautyProducts = listOf(
    BeautyProductItem(
        id = 1,
        name = "PATRICK TA – Major Headlines Double-Take Crème & Powder Blush Duo",
        category = "Maquillaje",
        description = "Rubor en dúo que incluye una fórmula en crema y otra en polvo. Permite crear un efecto de mejillas rosadas y naturales, combinando ambas texturas para conseguir mayor dimensión y duración. El empaque es compacto y elegante",
        price = 39.50,
        imageRes = R.drawable.producto_1
    ),
    BeautyProductItem(
        id = 2,
        name = "RARE BEAUTY – Soft Pinch Liquid Blush",
        category = "Maquillaje",
        description = "Rubor líquido de alta pigmentación que aporta color a las mejillas. Se necesita muy poca cantidad para obtener un resultado visible y se puede difuminar para conseguir desde un acabado natural hasta uno más intenso.",
        price = 38.00,
        imageRes = R.drawable.producto_2
    ),
    BeautyProductItem(
        id = 3,
        name = "ONE/SIZE by Patrick Starrr – On ’Til Dawn Mattifying Waterproof Setting Spray",
        category = "Maquillaje",
        description = "Spray fijador de maquillaje diseñado para prolongar su duración. Ayuda a controlar el brillo, matificar la piel y hacer que el maquillaje resista la humedad, el sudor y el agua.",
        price = 45.00,
        imageRes = R.drawable.producto_3
    ),
    BeautyProductItem(
        id = 4,
        name = "DIOR – Dior Forever Skin Glow Foundation",
        category = "Maquillaje",
        description = "Base de maquillaje que proporciona cobertura y un acabado luminoso y natural. Ayuda a unificar el tono de la piel y disimular imperfecciones, dejando un aspecto radiante sin que la piel se vea excesivamente mate. Tiene una textura ligera y cómoda para uso diario.",
        price = 70.50,
        imageRes = R.drawable.producto_4
    ),
    BeautyProductItem(
        id = 5,
        name = "e.l.f. COSMETICS – Hydrating Camo Concealer Satin Finish",
        category = "Maquillaje",
        description = "Corrector de cobertura alta con acabado satinado. Sirve para cubrir ojeras, manchas, rojeces e imperfecciones. Su fórmula hidratante ayuda a que la zona se vea menos seca y con un acabado más natural.",
        price = 34.00,
        imageRes = R.drawable.producto_5
    ),
    BeautyProductItem(
        id = 6,
        name = "SKIN1004 – Madagascar Centella Ampoule",
        category = "Skincare",
        description = "Sérum facial con centella asiática que ayuda a calmar la piel, reducir la sensación de irritación, aportar hidratación y favorecer una piel más equilibrada. Su textura es ligera y acuosa.",
        price = 26.00,
        imageRes = R.drawable.producto_6
    ),
    BeautyProductItem(
        id = 7,
        name = "LA ROCHE-POSAY – Toleriane Double Cleanser Foaming Gel",
        category = "Skincare",
        description = "Gel limpiador facial que elimina suciedad, grasa, residuos y maquillaje ligero. Está formulado para limpiar la piel sin dejarla excesivamente tirante y es adecuado para piel sensible.",
        price = 24.50,
        imageRes = R.drawable.producto_7
    ),
    BeautyProductItem(
        id = 8,
        name = "CeraVe – Moisturizing Cream",
        category = "Skincare",
        description = "Crema hidratante para rostro y cuerpo. Contiene tres ceramidas esenciales y ácido hialurónico, que ayudan a restaurar la barrera protectora de la piel y mantenerla hidratada. Especialmente indicada para piel normal a seca.",
        price = 15.50,
        imageRes = R.drawable.producto_8
    ),
    BeautyProductItem(
        id = 9,
        name = "EUCERIN – Sun Face Photoaging Control SPF 50+ Sun Fluid",
        category = "Skincare",
        description = "Protector solar facial de amplio espectro SPF 50+ que ayuda a proteger la piel de los rayos UVA y UVB y a prevenir el fotoenvejecimiento, como las arrugas y la pérdida de elasticidad. Tiene una textura fluida y ligera.",
        price = 22.00,
        imageRes = R.drawable.producto_9
    ),
    BeautyProductItem(
        id = 10,
        name = "eos – Shea Better 24H Moisture Body Lotion, Vanilla Cashmere",
        category = "Cuidado Corporal",
        description = "Loción corporal hidratante con manteca de karité y aceites nutritivos. Ayuda a suavizar la piel y mantenerla hidratada durante el día. Tiene un aroma dulce, cremoso y cálido a vainilla y cashmere.",
        price = 21.00,
        imageRes = R.drawable.producto_10
    ),
    BeautyProductItem(
        id = 11,
        name = "VALENTINO – Uomo Born in Roma Intense Eau de Parfum",
        category = "Perfumes",
        description = "Perfume masculino de Valentino, con un aroma intenso, elegante y sensual. Combina notas ambarinas, vainilla y lavanda, creando una fragancia cálida y sofisticada. Es ideal para ocasiones especiales, citas o para la noche, aunque también puede utilizarse si se prefieren perfumes intensos.",
        price = 110.00,
        imageRes = R.drawable.producto_11
    ),
    BeautyProductItem(
        id = 12,
        name = "CAROLINA HERRERA – Good Girl Blush Eau de Parfum",
        category = "Perfumes",
        description = "Perfume femenino de la colección Good Girl, presentado en el icónico frasco con forma de tacón, en tonos rosados. Tiene un aroma floral, femenino, romántico y ligeramente dulce. Combina notas florales con un toque cálido y cremoso, ideal para uso diario, citas y ocasiones especiales.",
        price = 168.00,
        imageRes = R.drawable.producto_12
    ),
    BeautyProductItem(
        id = 13,
        name = "ARMAF – Club de Nuit Woman Eau de Parfum",
        category = "Perfumes",
        description = "Perfume femenino de la línea Club de Nuit. Tiene un aroma floral, frutal y dulce, con un toque elegante y sofisticado. Es una fragancia versátil que puede utilizarse tanto durante el día como por la noche y es conocida por ofrecer una buena duración y proyección.",
        price = 42.00,
        imageRes = R.drawable.producto_13
    ),
    BeautyProductItem(
        id = 14,
        name = "LANCÔME – La Vie Est Belle Intensément Eau de Parfum",
        category = "Perfumes",
        description = "Perfume femenino de aroma dulce, intenso, floral y frutal. Combina frambuesa, iris rojo, jazmín, vainilla roja y sándalo, creando una fragancia cálida, sensual y envolvente. Tiene un toque frutal dulce al inicio y un fondo cremoso y cálido. Ideal para citas, salidas, ocasiones especiales y para quienes aman los perfumes dulces que dejan una estela marcada.",
        price = 62.00,
        imageRes = R.drawable.producto_14
    ),
    BeautyProductItem(
        id = 15,
        name = "LATTAFA – Yara Candy Eau de Parfum",
        category = "Perfumes",
        description = "Perfume femenino de estilo gourmand, frutal, dulce y azucarado. Huele a una combinación de frutas dulces y caramelos de fresa, con un fondo cremoso de vainilla, almizcle, ámbar y sándalo. Es una fragancia divertida, juvenil, dulce y muy femenina, ideal para el día a día, salidas casuales y para quienes disfrutan de aromas que recuerdan a postres y golosinas.",
        price = 19.00,
        imageRes = R.drawable.producto_15
    )
)

@Composable
fun ProductsScreen(
    cartCount: Int = 0,
    onBack: () -> Unit = {},
    onOpenCart: () -> Unit = {},
    onOpenAccount: () -> Unit = {},
    onAddToCart: (BeautyProductItem) -> Unit = {},
    modifier: Modifier = Modifier,
    onOpenDetail: (Int) -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBackground)
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledIconButton(
                onClick = onBack,
                modifier = Modifier.size(44.dp),
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = CreamBackground
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = "Abrir menú"
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onOpenAccount) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = "Mi cuenta",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }

                OutlinedButton(
                    onClick = onOpenCart,
                    border = BorderStroke(1.dp, CardBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Carrito ($cartCount)")
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Catálogo de Belleza",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(3.dp)
                            .clip(RoundedCornerShape(50.dp))
                            .background(GoldAccent)
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Maquillaje, Skincare, Cuidado Corporal y Perfumes",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(beautyProducts, key = { it.id }) { product ->
                BeautyProductGridCard(
                    product = product,
                    onOpenDetail = { onOpenDetail(product.id) },
                    onAddClick = { onAddToCart(product) }
                )
            }
        }
    }
}

@Composable
private fun BeautyProductGridCard(
    product: BeautyProductItem,
    onOpenDetail: () -> Unit,
    onAddClick: () -> Unit
) {
    Card(
        onClick = onOpenDetail,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, CardBorder),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Image(
                painter = painterResource(id = product.imageRes),
                contentDescription = product.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = product.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$${String.format("%.2f", product.price)}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Button(
                    onClick = onAddClick,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(34.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text(
                        text = "Agregar",
                        style = MaterialTheme.typography.labelMedium,
                        maxLines = 1
                    )
                }
            }
        }
    }
}