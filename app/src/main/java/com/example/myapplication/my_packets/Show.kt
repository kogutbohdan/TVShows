package com.example.myapplication.my_packets

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

data class Rating(
	@SerializedName("average")
	val average:Double?
)  {
}

data class Image(
	@SerializedName("medium")
	val medium:String,
	@SerializedName("original")
	val original:String
)


data class Show(
	@SerializedName("id")
	val id:Int,
	@SerializedName("url")
	val url:String,
	@SerializedName("name")
	val name:String,
	@SerializedName("rating")
	val rating:Rating,
	@SerializedName("genres")
	val genres:List<String>,
	@SerializedName("status")
	val status:String,
	@SerializedName("premiered")
	val premiered:String,
	@SerializedName("image")
	val image:Image?,
	@SerializedName("summary")
	val summary: String?
)


data class ShowResponse(
	@SerializedName("score")
	val score:Double,
	@SerializedName("show")
	val show:Show
)