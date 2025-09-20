package com.example.lnaguagebooster.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.lnaguagebooster.R
import com.example.lnaguagebooster.data.Word
import com.example.lnaguagebooster.db.WordDBHelper
import soup.neumorphism.NeumorphImageButton


//for adapter recyclerView we inherit RecyclerView.Adapter<and give our holder class that we write in main class>
//we have to override 3 function
class WordAdapter(
    val context: Context,
    private val data: List<Word>,
    private val wordDBHelper: WordDBHelper
) :
    RecyclerView.Adapter<WordAdapter.WordHolder>() {

    class WordHolder(v: View) : RecyclerView.ViewHolder(v), View.OnClickListener {
        //here we initialize the value
        var img: ImageView = v.findViewById(R.id.word_img)
        var txt: TextView = v.findViewById(R.id.word_txt)
        var star: NeumorphImageButton = v.findViewById(R.id.word_star)
        var border: View = v.findViewById(R.id.word_border)
        override fun onClick(v: View?) {
            //Toast.makeText()
        }
    }

    //check the value if be null do this function to make view and give it to wordHolder to initialize tha values
    //this function call wordHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordHolder {
        //inflate is our view that we first make layoutInflater with this code(LayoutInflater.from(context))
        val inflate = LayoutInflater.from(context)
            .inflate(R.layout.word_item, parent, false)//next we use inflater to get view
        return WordHolder(inflate)//we give view to wordHolder to initialize the value with view
    }

    override fun getItemCount(): Int {
        return data.size
    }

    @SuppressLint("SetTextI18n")
    //now we assign the values from date to the variables
    override fun onBindViewHolder(holder: WordHolder, position: Int) {
        val item = data[position]
        holder.txt.text = "${item.keyword} : ${item.meaning}"

        //we remove the last line
        if (position == data.size - 1) {
            holder.border.visibility = View.GONE
        }

        changeStar(holder, item)
        holder.star.setOnClickListener {
            item.stared = !item.stared
            wordDBHelper.update(item)
            changeStar(holder, item)
        }

        //holder.img.setImageResource()
        //we get a random photo with glide
        //glide is a library for set photos from internet to our app
        val url = "https://picsum.photos/70?rand=${System.currentTimeMillis()}"
        Glide.with(context).load(url).centerCrop().placeholder(R.drawable.progress_activity)
            .into(holder.img)

        holder.itemView.setOnClickListener{
            
        }
    }


    //function for change star
    private fun changeStar(
        holder: WordHolder,
        item: Word
    ) {
        holder.star.setImageResource(
            if (item.stared)
                R.drawable.stars_fill
            else R.drawable.star_svg
        )
    }
}