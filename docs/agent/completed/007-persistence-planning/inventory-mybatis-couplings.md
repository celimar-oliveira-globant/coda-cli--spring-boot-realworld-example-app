# Inventário — Acoplamentos MyBatis (Slice 007)

## Resumo quantitativo
- Mappers Java (`infrastructure/mybatis/mapper`): **4**
- Read services MyBatis (`infrastructure/mybatis/readservice`): **6**
- XML de mapeamento (`src/main/resources/mapper`): **11**
- Repositórios MyBatis (write side): **4**

## Write side (DDD repositories)
Interfaces de domínio:
- `core/article/ArticleRepository`
- `core/comment/CommentRepository`
- `core/favorite/ArticleFavoriteRepository`
- `core/user/UserRepository`

Implementações MyBatis:
- `MyBatisArticleRepository`
- `MyBatisCommentRepository`
- `MyBatisArticleFavoriteRepository`
- `MyBatisUserRepository`

### Principais consumidores (write)
- REST APIs: `ArticleApi`, `ArticleFavoriteApi`, `CommentsApi`, `ProfileApi`, `UsersApi`
- GraphQL mutations: `ArticleMutation`, `CommentMutation`, `RelationMutation`, `UserMutation`
- Segurança: `JwtTokenFilter` usa `UserRepository`
- Application services/validators: `UserService`, validadores de duplicidade, `ArticleCommandService`

## Read side (CQRS query path)
Read services MyBatis:
- `ArticleReadService`
- `ArticleFavoritesReadService`
- `CommentReadService`
- `TagReadService`
- `UserReadService`
- `UserRelationshipQueryService`

Application query services dependentes:
- `ArticleQueryService`
- `CommentQueryService`
- `ProfileQueryService`
- `TagsQueryService`
- `UserQueryService`

### Principais consumidores (read)
- REST APIs: `ArticlesApi`, `ArticleApi`, `CommentsApi`, `CurrentUserApi`, `TagsApi`, `UsersApi`, `ProfileApi`, `ArticleFavoriteApi`
- GraphQL datafetchers: `ArticleDatafetcher`, `CommentDatafetcher`, `MeDatafetcher`, `ProfileDatafetcher`, `TagDatafetcher`

## Pontos técnicos críticos para migração
1. **SQL em XML com lógica de paginação e filtros**
   - Ex.: `ArticleReadService.xml` usa filtros dinâmicos + cursor (`NEXT/PREV`) + paginação mista.
2. **ResultMaps compartilhados**
   - `TransferData.xml` centraliza `resultMap` para `ArticleData`, `CommentData`, `ProfileData`.
3. **Acoplamento a Joda-Time**
   - `DateTimeHandler` MyBatis e queries baseadas em `created_at` com `DateTime`.
4. **Coexistência REST + GraphQL**
   - Mesmo backend de consulta alimenta ambos os contratos, exigindo paridade funcional.

## Implicações de desenho para JPA
- Migrar apenas write side primeiro reduz risco de quebra de consultas complexas.
- Read side pode exigir abordagem híbrida (JPA + native query / projection / jdbc template) no curto prazo.
- Ordem recomendada: estabilizar entidades + repositórios de comando, depois tratar query services por domínio.
