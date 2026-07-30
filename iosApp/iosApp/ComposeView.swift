//
//  ComposeView.swift
//  iosApp
//
//  Created by Macbook on 29/07/2026.
//

import SwiftUI
import SharedUI

struct ComposeView: UIViewControllerRepresentable  {

    func makeUIViewController(context: Context) -> UIViewController {
        return MainViewControllerKt.MainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewControllerType, context: Context) {}
}
