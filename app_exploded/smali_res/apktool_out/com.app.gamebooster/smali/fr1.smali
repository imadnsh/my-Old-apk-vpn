.class public abstract Lfr1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LLV0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, LCu2;->c:Lqu2;

    sget-object v1, LCu2;->e:Lwu2;

    invoke-static {}, Lkr1;->v()Lkr1;

    move-result-object v2

    new-instance v3, LLV0;

    invoke-direct {v3, v0, v1, v2}, LLV0;-><init>(LCu2;LCu2;Lkr1;)V

    sput-object v3, Lfr1;->a:LLV0;

    return-void
.end method
