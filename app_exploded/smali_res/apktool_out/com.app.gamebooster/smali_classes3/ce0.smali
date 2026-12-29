.class public final Lce0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv32;


# static fields
.field public static final c:[Ljava/lang/String;

.field public static final d:[Ljava/lang/String;


# instance fields
.field public final a:Landroid/database/sqlite/SQLiteDatabase;

.field public final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const-string v4, " OR IGNORE "

    const-string v5, " OR REPLACE "

    const-string v0, ""

    const-string v1, " OR ROLLBACK "

    const-string v2, " OR ABORT "

    const-string v3, " OR FAIL "

    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lce0;->c:[Ljava/lang/String;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    sput-object v0, Lce0;->d:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {p1}, Landroid/database/sqlite/SQLiteDatabase;->getAttachedDbs()Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lce0;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final L(Ljava/lang/String;)LA32;
    .locals 2

    new-instance v0, Lie0;

    iget-object v1, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object p1

    const-string v1, "delegate.compileStatement(sql)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p1}, Lie0;-><init>(Landroid/database/sqlite/SQLiteStatement;)V

    return-object v0
.end method

.method public final S(Lz32;Landroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 8

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.query"

    invoke-interface {p1}, Lz32;->c()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    :goto_0
    move-object v1, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    :try_start_0
    iget-object v2, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-interface {p1}, Lz32;->c()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lce0;->d:[Ljava/lang/String;

    new-instance v3, Lae0;

    const/4 v0, 0x0

    invoke-direct {v3, p1, v0}, Lae0;-><init>(Ljava/lang/Object;I)V

    const-string p1, "sql"

    invoke-static {v4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    move-object v7, p2

    invoke-virtual/range {v2 .. v7}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    move-result-object p1

    const-string p2, "sQLiteDatabase.rawQueryW\u2026ationSignal\n            )"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v1, :cond_1

    sget-object p2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v1, p2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_4

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_3

    :cond_1
    :goto_2
    if-eqz v1, :cond_2

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    return-object p1

    :goto_3
    if-eqz v1, :cond_3

    :try_start_1
    sget-object p2, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v1, p2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v1, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_4
    if-eqz v1, :cond_4

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_4
    throw p1
.end method

.method public final V(Ljava/lang/String;)Landroid/database/Cursor;
    .locals 1

    const-string v0, "query"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LHU1;

    invoke-direct {v0, p1}, LHU1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lce0;->l(Lz32;)Landroid/database/Cursor;

    move-result-object p1

    return-object p1
.end method

.method public final b0()Z
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->inTransaction()Z

    move-result v0

    return v0
.end method

.method public final c([Ljava/lang/Object;)V
    .locals 3

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const-string v1, "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)"

    if-eqz v0, :cond_0

    const-string v2, "db.sql.query"

    invoke-interface {v0, v2, v1}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    :try_start_0
    iget-object v2, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v2, v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V

    if-eqz v0, :cond_1

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_2
    return-void

    :goto_2
    if-eqz v0, :cond_3

    :try_start_1
    sget-object v1, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v0, v1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v0, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    throw p1
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteClosable;->close()V

    return-void
.end method

.method public final e0()Z
    .locals 2

    const-string v0, "sQLiteDatabase"

    iget-object v1, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->isWriteAheadLoggingEnabled()Z

    move-result v0

    return v0
.end method

.method public final isOpen()Z
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    move-result v0

    return v0
.end method

.method public final k()V
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    return-void
.end method

.method public final l(Lz32;)Landroid/database/Cursor;
    .locals 6

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const-string v2, "db.sql.query"

    invoke-interface {p1}, Lz32;->c()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    :try_start_0
    new-instance v2, Lbe0;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, Lbe0;-><init>(Ljava/lang/Object;I)V

    iget-object v3, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    new-instance v4, Lae0;

    const/4 v5, 0x1

    invoke-direct {v4, v2, v5}, Lae0;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1}, Lz32;->c()Ljava/lang/String;

    move-result-object p1

    sget-object v2, Lce0;->d:[Ljava/lang/String;

    invoke-virtual {v3, v4, p1, v2, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQueryWithFactory(Landroid/database/sqlite/SQLiteDatabase$CursorFactory;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p1

    const-string v1, "delegate.rawQueryWithFac\u2026EMPTY_STRING_ARRAY, null)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v0, :cond_1

    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, v1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_2
    return-object p1

    :goto_2
    if-eqz v0, :cond_3

    :try_start_1
    sget-object v1, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v0, v1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v0, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    throw p1
.end method

.method public final m(Ljava/lang/String;)V
    .locals 2

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string v1, "db.sql.query"

    invoke-interface {v0, v1, p1}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    :try_start_0
    const-string v1, "sql"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1, p1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    if-eqz v0, :cond_1

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Landroid/database/SQLException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_2
    return-void

    :goto_2
    if-eqz v0, :cond_3

    :try_start_1
    sget-object v1, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v0, v1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v0, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-eqz v0, :cond_4

    invoke-interface {v0}, Lio/sentry/p0;->e()V

    :cond_4
    throw p1
.end method

.method public final t()V
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V

    return-void
.end method

.method public final u()V
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransactionNonExclusive()V

    return-void
.end method

.method public final x()V
    .locals 1

    iget-object v0, p0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    return-void
.end method
