package mo.study.brochures.data.brochure.datasource.remote

import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.descriptors.buildClassSerialDescriptor
import kotlinx.serialization.descriptors.element
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonDecoder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonEncoder
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement
import kotlinx.serialization.json.jsonObject
import mo.study.brochures.data.brochure.datasource.remote.model.ShelfBrochureApiModel
import mo.study.brochures.data.brochure.datasource.remote.model.ShelfContentApiModel

/**
 * Custom JSON serializer to decode only brochure payloads from the mixed `content` field.
 *
 * Why: the API returns a polymorphic `content` shape (object for brochures, array for banners).
 * Using this serializer lets us safely ignore non-brochure payloads and keep models type-safe.
 *
 * Performance: avoids decoding large banner arrays we do not display, reducing allocations and
 * parse work while keeping parsing single-pass at the network boundary.
 *
 * Side effects: non-brochure payloads are intentionally discarded, so their data is not available
 * downstream without changing this serializer.
 */
object ShelfContentSerializer : KSerializer<ShelfContentApiModel> {
    override val descriptor: SerialDescriptor = buildClassSerialDescriptor("ShelfContent") {
        element<String?>("contentType")
        element<JsonElement?>("content")
    }

    override fun deserialize(decoder: Decoder): ShelfContentApiModel {
        val input = decoder as? JsonDecoder
            ?: throw SerializationException("ShelfContentSerializer can only be used with JSON")
        val jsonObject = input.decodeJsonElement().jsonObject
        val contentType = jsonObject.stringOrNull("contentType")
        val contentElement = jsonObject["content"]

        val content = when (contentType) {
            "brochure", "brochurePremium" -> contentElement.decodeBrochure(input.json)
            else -> null
        }

        return ShelfContentApiModel(
            contentType = contentType,
            content = content
        )
    }

    override fun serialize(encoder: Encoder, value: ShelfContentApiModel) {
        val output = encoder as? JsonEncoder
            ?: throw SerializationException("ShelfContentSerializer can only be used with JSON")
        val contentElement = when (val payload = value.content) {
            is ShelfBrochureApiModel -> output.json.encodeToJsonElement(
                ShelfBrochureApiModel.serializer(),
                payload
            )
            else -> JsonNull
        }
        val contentTypeElement = value.contentType?.let { JsonPrimitive(it) } ?: JsonNull
        output.encodeJsonElement(
            JsonObject(
                mapOf(
                    "contentType" to contentTypeElement,
                    "content" to contentElement
                )
            )
        )
    }

    private fun JsonObject.stringOrNull(key: String): String? {
        val primitive = this[key] as? JsonPrimitive ?: return null
        return if (primitive.isString) primitive.content else null
    }

    private fun JsonElement?.decodeBrochure(json: Json): ShelfBrochureApiModel? {
        return this?.runCatching {
            json.decodeFromJsonElement<ShelfBrochureApiModel>(this)
        }?.getOrNull()
    }

}
