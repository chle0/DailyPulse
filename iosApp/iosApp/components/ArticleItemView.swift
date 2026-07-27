//
//  ArticleItemView.swift
//  iosApp
//
//  Created by Macbook on 23/07/2026.
//

import SwiftUI
import SharedLogic

struct ArticleItemView: View {
    var article: NewsArticle
    var body: some View {
        VStack(alignment: .leading, spacing:8){
            AsyncImage(url: URL(string:article.imageUrl )) {phase in
                if phase.image != nil{
                    phase.image!
                        .resizable()
                        .aspectRatio(contentMode: .fit)
                }else if phase.error != nil{
                    Text("Image Load Error")
                }else{
                    ProgressView()
                }
            }
            Text(article.title)
                .font(.title)
                .fontWeight(.bold)
            Text(article.desc)
            Text(article.date).frame(maxWidth: .infinity, alignment: .trailing).foregroundStyle(.gray)
            
        }.padding(16)
    }
}
