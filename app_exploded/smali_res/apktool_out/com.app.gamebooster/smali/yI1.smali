.class public final LyI1;
.super LzI1;
.source "SourceFile"


# static fields
.field public static final c:LyI1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LyI1;

    const-string v1, "Unit"

    sget-object v2, LOF1;->f:LOF1;

    invoke-direct {v0, v1, v2}, LzI1;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    sput-object v0, LyI1;->c:LyI1;

    return-void
.end method
