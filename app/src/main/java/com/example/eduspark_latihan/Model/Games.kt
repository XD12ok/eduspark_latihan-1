package com.example.eduspark_latihan.Model

import android.os.Parcel
import android.os.Parcelable
import androidx.core.flagging.Flags

data class Games(
    val ID: Int,
    val Name: String,
    val CategoryId: String,
    val TotalPlayers: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readInt()
    )

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID)
        parcel.writeString(Name)
        parcel.writeString(CategoryId)
        parcel.writeInt(TotalPlayers)
    }
    companion object CREATOR : Parcelable.Creator<Games> {
        override fun createFromParcel(parcel: Parcel): Games {
            return Games(parcel)
        }

        override fun newArray(size: Int): Array<Games?> {
            return arrayOfNulls(size)
        }
    }
}
