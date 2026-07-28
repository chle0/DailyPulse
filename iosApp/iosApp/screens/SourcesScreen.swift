//
//  SourcesScreen.swift
//  iosApp
//
//  Created by Macbook on 28/07/2026.
//

import SwiftUI
import SharedLogic

extension SourcesScreen {

    @MainActor
    class SourcesViewModelWrapper: ObservableObject {

        private let viewModel = SourcesInjector().sourcesViewModel

        @Published var sourcesState: SourcesState

        init() {
            sourcesState = viewModel.currentState()
        }

        func startObserving() {
            viewModel.observeSources { [weak self] state in
                Task { @MainActor in
                    self?.sourcesState = state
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

struct SourcesScreen: View {
    @Environment(\.dismiss)
    private var dismiss
    
    @ObservedObject private(set) var viewModel:SourcesScreen.SourcesViewModelWrapper
    
    var body: some View {
        NavigationStack{
            VStack{
                if let error = viewModel.sourcesState.error{
                    ErrorMessage(message: error)
                    }
                                   
                if viewModel.sourcesState.loading {
                    Loader()
                }
                if !viewModel.sourcesState.sources.isEmpty{
                    ScrollView{
                        LazyVStack(spacing: 10){
                            ForEach(viewModel.sourcesState.sources, id: \.self) { source in
                                SourceItemView(name:source.name, description: source.desc, origin:source.origin)
                            }
                        }
                    }
                }
            }
        }
        .onAppear { viewModel.startObserving() }
        .onDisappear { viewModel.stopObserving() }
        .navigationTitle("Sources")
        .toolbar {
            ToolbarItem(placement: .primaryAction) {
                Button {
                    dismiss()
                } label: {
                    Text("Go Back")
                        .bold()
                }
            }
        }
    }
}
