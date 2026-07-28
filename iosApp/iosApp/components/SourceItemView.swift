//
//  SourceItemView.swift
//  iosApp
//
//  Created by Macbook on 28/07/2026.
//

import SwiftUI

struct SourceItemView: View {
    let name:String
    let description:String
    let origin:String
    
    var body: some View {
        VStack(alignment: .leading, spacing: 8) {
                    Text(name)
                        .font(.title)
                        .fontWeight(.bold)
                    Text(description)
                    Text(origin).frame(maxWidth: .infinity, alignment: .trailing).foregroundStyle(.gray)
                }
                .padding(16)
    }
}

