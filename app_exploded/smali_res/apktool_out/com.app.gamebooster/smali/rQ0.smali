.class public final synthetic LrQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:F

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lh11;FII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrQ0;->a:Lh11;

    iput p2, p0, LrQ0;->b:F

    iput p3, p0, LrQ0;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, LrQ0;->a:Lh11;

    iget v1, p0, LrQ0;->b:F

    iget v2, p0, LrQ0;->c:I

    invoke-static {v0, v1, v2, p1, p2}, Lbz0;->b(Lh11;FILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
