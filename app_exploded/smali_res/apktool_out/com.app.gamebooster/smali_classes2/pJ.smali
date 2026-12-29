.class public final synthetic LpJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LJs2;

.field public final synthetic b:Z

.field public final synthetic c:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(LJs2;ZLandroid/graphics/Bitmap;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpJ;->a:LJs2;

    iput-boolean p2, p0, LpJ;->b:Z

    iput-object p3, p0, LpJ;->c:Landroid/graphics/Bitmap;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x31

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LpJ;->a:LJs2;

    iget-boolean v1, p0, LpJ;->b:Z

    iget-object v2, p0, LpJ;->c:Landroid/graphics/Bitmap;

    invoke-static {v0, v1, v2, p1, p2}, LrJ;->a(LJs2;ZLandroid/graphics/Bitmap;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
