//
//  AboutDeviceScreen.swift
//  iosApp
//
//  Created by Ahmad Raza Hamayun on 20/07/2026.
//

import SwiftUI

struct AboutDeviceScreen: View {
    @Environment(\.dismiss)
    private var dismiss
    var body: some View {
        NavigationStack{
            AboutListView()
                .navigationTitle("About Device")
                .toolbar{
                    ToolbarItem(placement: .topBarTrailing){
                        Button("Done") {
                            dismiss()
                        }
                    }
                }
        }
    }
}
