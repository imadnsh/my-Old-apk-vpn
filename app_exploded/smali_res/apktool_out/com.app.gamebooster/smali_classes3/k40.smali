.class public final synthetic Lk40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(FFFI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lk40;->a:F

    iput p2, p0, Lk40;->b:F

    iput p3, p0, Lk40;->c:F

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

    iget v0, p0, Lk40;->a:F

    iget v1, p0, Lk40;->b:F

    iget v2, p0, Lk40;->c:F

    invoke-static {v0, v1, v2, p1, p2}, Lr40;->i(FFFLXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
