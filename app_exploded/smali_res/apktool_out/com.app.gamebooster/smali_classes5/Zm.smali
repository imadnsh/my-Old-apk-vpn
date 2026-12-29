.class public final LZm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq72;


# instance fields
.field public final a:Lc72;

.field public final b:Ljr;


# direct methods
.method public constructor <init>(Lc72;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZm;->a:Lc72;

    const/4 p1, 0x0

    const/4 v0, 0x7

    const/4 v1, 0x0

    invoke-static {v1, v0, p1}, Luh0;->a(IILcr;)Ljr;

    move-result-object p1

    iput-object p1, p0, LZm;->b:Ljr;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    iget-object v0, p0, LZm;->b:Ljr;

    sget-object v1, LTi2;->a:LTi2;

    invoke-interface {v0, v1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
