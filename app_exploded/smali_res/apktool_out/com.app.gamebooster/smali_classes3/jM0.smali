.class public final LjM0;
.super LFB1;
.source "SourceFile"

# interfaces
.implements LqM0;


# instance fields
.field public final f:LH9;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 1

    const/16 v0, 0x12

    invoke-direct {p0, v0}, LFB1;-><init>(I)V

    new-instance v0, LH9;

    invoke-direct {v0}, LH9;-><init>()V

    iput-object v0, p0, LjM0;->f:LH9;

    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final g0()LH9;
    .locals 1

    iget-object v0, p0, LjM0;->f:LH9;

    return-object v0
.end method
