.class public final synthetic LTs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lbz;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(FILbz;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LTs1;->a:F

    iput-object p3, p0, LTs1;->b:Lbz;

    iput p2, p0, LTs1;->c:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, LYP1;

    new-instance v0, LIs1;

    iget v1, p0, LTs1;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    iget-object v2, p0, LTs1;->b:Lbz;

    invoke-static {v1, v2}, Lfk0;->u(Ljava/lang/Comparable;Lbz;)Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v3, p0, LTs1;->c:I

    invoke-direct {v0, v1, v3, v2}, LIs1;-><init>(FILbz;)V

    sget-object v1, LWP1;->a:[LqF0;

    sget-object v1, LUP1;->c:LXP1;

    sget-object v2, LWP1;->a:[LqF0;

    const/4 v3, 0x1

    aget-object v2, v2, v3

    invoke-interface {p1, v1, v0}, LYP1;->a(LXP1;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
