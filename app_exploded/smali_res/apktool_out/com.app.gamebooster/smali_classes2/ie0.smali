.class public final Lie0;
.super Lhe0;
.source "SourceFile"

# interfaces
.implements LA32;


# instance fields
.field public final b:Landroid/database/sqlite/SQLiteStatement;


# direct methods
.method public constructor <init>(Landroid/database/sqlite/SQLiteStatement;)V
    .locals 0

    invoke-direct {p0, p1}, Lhe0;-><init>(Landroid/database/sqlite/SQLiteProgram;)V

    iput-object p1, p0, Lie0;->b:Landroid/database/sqlite/SQLiteStatement;

    return-void
.end method


# virtual methods
.method public final F()J
    .locals 4

    iget-object v0, p0, Lie0;->b:Landroid/database/sqlite/SQLiteStatement;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x3a

    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "db.sql.query"

    invoke-interface {v2, v3, v1}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeInsert()J

    move-result-wide v2

    if-eqz v1, :cond_1

    sget-object v0, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v1, v0}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz v1, :cond_2

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    return-wide v2

    :goto_2
    if-eqz v1, :cond_3

    :try_start_1
    sget-object v2, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v1, v2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v1, v0}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-eqz v1, :cond_4

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_4
    throw v0
.end method

.method public final n()I
    .locals 4

    iget-object v0, p0, Lie0;->b:Landroid/database/sqlite/SQLiteStatement;

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x3a

    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(I)I

    move-result v2

    add-int/lit8 v2, v2, 0x2

    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "db.sql.query"

    invoke-interface {v2, v3, v1}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    :try_start_0
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->executeUpdateDelete()I

    move-result v0

    if-eqz v1, :cond_1

    sget-object v2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v1, v2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_1
    if-eqz v1, :cond_2

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    return v0

    :goto_2
    if-eqz v1, :cond_3

    :try_start_1
    sget-object v2, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    invoke-interface {v1, v2}, Lio/sentry/p0;->a(Lio/sentry/l3;)V

    invoke-interface {v1, v0}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_3
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    if-eqz v1, :cond_4

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_4
    throw v0
.end method
