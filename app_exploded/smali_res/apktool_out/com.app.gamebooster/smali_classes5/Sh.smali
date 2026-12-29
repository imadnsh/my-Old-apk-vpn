.class public final LSh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPW;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LK50;


# direct methods
.method public constructor <init>(LK50;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSh;->b:LK50;

    iput p2, p0, LSh;->a:I

    return-void
.end method


# virtual methods
.method public final e(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, LSh;->b:LK50;

    iget v1, p0, LSh;->a:I

    invoke-virtual {v0, v1, p1}, LK50;->e(ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method public final q()Landroid/graphics/drawable/Drawable;
    .locals 2

    iget-object v0, p0, LSh;->b:LK50;

    iget v1, p0, LSh;->a:I

    invoke-virtual {v0, v1}, LK50;->d(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    return-object v0
.end method
