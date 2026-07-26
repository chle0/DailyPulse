//
//  ErrorMessage.swift
//  iosApp
//
//  Created by Macbook on 23/07/2026.
//

import SwiftUI

struct ErrorMessage: View {
    var message: String
    var body: some View {
        Text(message).font(.title)
    }
}

#Preview {
    ErrorMessage(message: "Something Went Wrong")
}
