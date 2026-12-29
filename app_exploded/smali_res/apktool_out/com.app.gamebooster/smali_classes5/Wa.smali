.class public final LWa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq72;


# instance fields
.field public final a:Ljr;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, Luh0;->a(IILcr;)Ljr;

    move-result-object v0

    iput-object v0, p0, LWa;->a:Ljr;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, LWa;->a:Ljr;

    sget-object v1, LTi2;->a:LTi2;

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
