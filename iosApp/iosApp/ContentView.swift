import SwiftUI
import SharedLogic

struct ContentView: View {
    @State private var shouldOpenAbout = false
    @State private var shouldOpenSources = false
    
    var body: some View{
        NavigationStack{
            ArticlesScreen()
                .toolbar{
                    ToolbarItem {
                    Button {
                        shouldOpenSources = true
                    } label: {
                        Label("Sources", systemImage: "list.bullet.rectangle")
                            .labelStyle(.titleAndIcon)
                    }
                    .fullScreenCover(isPresented: $shouldOpenSources) {
                        SourcesScreen(viewModel: .init())
                    }
                }
                    ToolbarItem {
                        Button { 
                        shouldOpenAbout = true
                    } label: {
                            Label("About", systemImage: "info.circle")
                                .labelStyle(.titleAndIcon)
                        }
                        .fullScreenCover(isPresented: $shouldOpenAbout){
                            AboutDeviceScreen()
                        }
                    }
                }

        }
        
    }

}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}

