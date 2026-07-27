//
//  ArticlesScreen.swift
//  iosApp
//
//  Created by Ahmad Raza Hamayun on 23/07/2026.
//

import SwiftUI
import SharedLogic

extension ArticlesScreen {

    @MainActor
    class ArticlesViewModelWrapper: ObservableObject {

        private let viewModel = ArticlesInjector().articlesViewModel
        
        func refresh() {
                viewModel.refresh()
            }

        @Published var articlesState: ArticlesState

        init() {
            articlesState = viewModel.currentState()
        }

        func startObserving() {
            viewModel.observeArticles { [weak self] state in
                Task { @MainActor in
                    self?.articlesState = state
                }
            }
        }

        func stopObserving() {
            viewModel.stopObserving()
        }

        deinit {
            viewModel.clear()
        }
    }
}

struct ArticlesScreen: View {

    @StateObject private var viewModel = ArticlesViewModelWrapper()

    var body: some View {
        VStack {
            AppBar()

            if viewModel.articlesState.loading {
                Loader()
            } else if let error = viewModel.articlesState.error {
                ErrorMessage(message: error)
            } else {
                ScrollView {
                    LazyVStack(spacing: 10) {
                        ForEach(viewModel.articlesState.newsArticles, id: \.self) { article in
                            ArticleItemView(article: article)
                        }
                    }
                }.refreshable {
                    viewModel.refresh()
                }
            }

            Spacer()
        }
        .onAppear { viewModel.startObserving() }
        .onDisappear { viewModel.stopObserving() }
    }
}
