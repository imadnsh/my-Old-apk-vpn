.class public final synthetic Lga;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIe0;


# instance fields
.field public final synthetic a:Lha;


# direct methods
.method public synthetic constructor <init>(Lha;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lga;->a:Lha;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LIb0;

    check-cast p2, Loc0;

    check-cast p3, Lhc0;

    check-cast p4, Lic0;

    iget-object v0, p0, Lga;->a:Lha;

    iget-object v1, v0, Lha;->e:LHb0;

    iget p3, p3, Lhc0;->a:I

    iget p4, p4, Lic0;->a:I

    check-cast v1, LJb0;

    invoke-virtual {v1, p1, p2, p3, p4}, LJb0;->b(LIb0;Loc0;II)Lmh2;

    move-result-object p1

    instance-of p2, p1, Llh2;

    const-string p3, "null cannot be cast to non-null type android.graphics.Typeface"

    if-nez p2, :cond_0

    new-instance p2, LpI1;

    iget-object p4, v0, Lha;->j:LpI1;

    invoke-direct {p2, p1, p4}, LpI1;-><init>(Lmh2;LpI1;)V

    iput-object p2, v0, Lha;->j:LpI1;

    iget-object p1, p2, LpI1;->d:Ljava/lang/Object;

    invoke-static {p1, p3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/graphics/Typeface;

    return-object p1

    :cond_0
    check-cast p1, Llh2;

    iget-object p1, p1, Llh2;->a:Ljava/lang/Object;

    invoke-static {p1, p3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/graphics/Typeface;

    return-object p1
.end method
