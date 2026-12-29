.class public final LLV0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjU;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LCu2;LCu2;Lkr1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LjU;

    const/16 v1, 0x13

    invoke-direct {v0, p1, p2, p3, v1}, LjU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, p0, LLV0;->a:LjU;

    iput-object p3, p0, LLV0;->b:Ljava/lang/Object;

    return-void
.end method
