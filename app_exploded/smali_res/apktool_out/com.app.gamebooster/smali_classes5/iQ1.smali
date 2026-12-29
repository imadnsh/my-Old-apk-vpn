.class public final LiQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA90;


# instance fields
.field public final a:LhQ1;


# direct methods
.method public constructor <init>(Lzs1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiQ1;->a:LhQ1;

    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LiQ1;->a:LhQ1;

    invoke-interface {v0, p2, p1}, LhQ1;->b(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
