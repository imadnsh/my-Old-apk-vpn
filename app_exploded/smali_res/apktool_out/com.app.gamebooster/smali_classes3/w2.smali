.class public final Lw2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:I

.field public c:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 0

    .line 1
    iput p1, p0, Lw2;->a:I

    iput p2, p0, Lw2;->b:I

    iput p3, p0, Lw2;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LQ80;)V
    .locals 1

    const-string v0, "field"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p1, v0}, Lw2;-><init>(LS80;I)V

    return-void
.end method

.method public constructor <init>(LS80;I)V
    .locals 1

    const-string v0, "field"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget v0, p1, LS80;->b:I

    iget p1, p1, LS80;->c:I

    invoke-direct {p0, v0, p1, p2}, Lw2;-><init>(III)V

    return-void
.end method
