.class public final LwI1;
.super LzI1;
.source "SourceFile"


# static fields
.field public static final c:LwI1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LwI1;

    const-string v1, "Boolean"

    sget-object v2, LOF1;->d:LOF1;

    invoke-direct {v0, v1, v2}, LzI1;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V

    sput-object v0, LwI1;->c:LwI1;

    return-void
.end method
