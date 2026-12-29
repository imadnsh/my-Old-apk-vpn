.class public final LQ62;
.super Lsh0;
.source "SourceFile"


# instance fields
.field public final synthetic k:Laz0;

.field public final synthetic l:LS62;


# direct methods
.method public constructor <init>(LS62;Laz0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LQ62;->l:LS62;

    iput-object p2, p0, LQ62;->k:Laz0;

    return-void
.end method


# virtual methods
.method public final P(I)V
    .locals 2

    iget-object v0, p0, LQ62;->l:LS62;

    const/4 v1, 0x1

    iput-boolean v1, v0, LS62;->n:Z

    iget-object v0, p0, LQ62;->k:Laz0;

    invoke-virtual {v0, p1}, Laz0;->y(I)V

    return-void
.end method

.method public final Q(Landroid/graphics/Typeface;)V
    .locals 2

    iget-object v0, p0, LQ62;->l:LS62;

    iget v1, v0, LS62;->d:I

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    iput-object p1, v0, LS62;->p:Landroid/graphics/Typeface;

    const/4 p1, 0x1

    iput-boolean p1, v0, LS62;->n:Z

    iget-object p1, v0, LS62;->p:Landroid/graphics/Typeface;

    const/4 v0, 0x0

    iget-object v1, p0, LQ62;->k:Laz0;

    invoke-virtual {v1, p1, v0}, Laz0;->z(Landroid/graphics/Typeface;Z)V

    return-void
.end method
