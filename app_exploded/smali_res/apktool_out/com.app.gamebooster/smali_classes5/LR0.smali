.class public final LLR0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Len0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LLR0$a;
    }
.end annotation


# instance fields
.field public final a:Lin0;

.field public final b:Lkn0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LLR0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LLR0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lin0;Lkn0;)V
    .locals 1

    const-string v0, "crashTelemetry"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLR0;->a:Lin0;

    iput-object p2, p0, LLR0;->b:Lkn0;

    return-void
.end method


# virtual methods
.method public final a(LfH;LkS0;Z)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "LogCrashReporter: "

    if-eqz p3, :cond_0

    const-string v3, "crash report"

    goto :goto_0

    :cond_0
    const-string v3, "non-fatal report"

    :goto_0
    const-string v4, "LogCrashReporter: saving "

    const-string v5, " for "

    invoke-static {v4, v3, v5}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v5, v0, LfH;->b:Ljava/lang/String;

    iget-object v6, v0, LfH;->c:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    iget-object v7, v1, LLR0;->b:Lkn0;

    move-object v8, v7

    check-cast v8, LU9;

    invoke-virtual {v8, v4}, LU9;->c(Ljava/lang/String;)V

    invoke-static {v6}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    move-object v11, v5

    goto :goto_1

    :cond_1
    move-object v11, v6

    :goto_1
    new-instance v9, LiS0;

    new-instance v4, Lkotlin/Pair;

    const-string v10, "exception.message"

    invoke-direct {v4, v10, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v6, v0, LfH;->d:Ljava/lang/String;

    new-instance v10, Lkotlin/Pair;

    const-string v12, "exception.stacktrace"

    invoke-direct {v10, v12, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    const-string v12, "exception.type"

    invoke-direct {v6, v12, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v0, LfH;->a:Ljava/lang/String;

    new-instance v5, Lkotlin/Pair;

    const-string v12, "ossdk.exception.thread.name"

    invoke-direct {v5, v12, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v10, v6, v5}, [Lkotlin/Pair;

    move-result-object v0

    invoke-static {v0}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v12

    invoke-static/range {p3 .. p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v4, Lkotlin/Pair;

    const-string v5, "ossdk.crash.fatal"

    invoke-direct {v4, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v4}, LgW0;->f0(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v13

    const/16 v15, 0x10

    const/16 v16, 0x0

    const/4 v14, 0x0

    move-object/from16 v10, p2

    invoke-direct/range {v9 .. v16}, LiS0;-><init>(LkS0;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :try_start_0
    new-instance v0, LMR0;

    const/4 v4, 0x0

    invoke-direct {v0, v1, v9, v4}, LMR0;-><init>(LLR0;LiS0;LyF;)V

    invoke-static {v0}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " saved and flushed"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    check-cast v7, LU9;

    invoke-virtual {v7, v0}, LU9;->c(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v2, "LogCrashReporter: failed to save "

    const-string v4, ": "

    invoke-static {v2, v3, v4}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8, v2}, LU9;->b(Ljava/lang/String;)V

    throw v0
.end method
