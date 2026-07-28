package com.ahmad.raza.dailypulse.articles.data

class ArticlesRepository(
    private val articlesDataSource: ArticlesDataSource, private val service: ArticlesService
) {

    suspend fun getArticles(forceFetch: Boolean): List<ArticleRaw> {
        if (forceFetch) {
            articlesDataSource.clearArticles()
            return fetchArticles()
        }
        val articlesDb = articlesDataSource.getAllArticles()
        println("Got ${articlesDb.size} from the database!!")

        if (articlesDb.isEmpty()) {
            fetchArticles()
        }
        return articlesDb
    }

    private suspend fun fetchArticles(): List<ArticleRaw> {
        val fetchedArticles = service.fetchArticles()
        articlesDataSource.insertArticles(fetchedArticles)
        return fetchedArticles
    }
}