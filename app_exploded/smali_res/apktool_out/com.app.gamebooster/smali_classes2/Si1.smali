.class public final synthetic LSi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LF92;

.field public final synthetic c:F

.field public final synthetic d:Lh11;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LF92;FLh11;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSi1;->a:Ljava/lang/String;

    iput-object p2, p0, LSi1;->b:LF92;

    iput p3, p0, LSi1;->c:F

    iput-object p4, p0, LSi1;->d:Lh11;

    iput p5, p0, LSi1;->e:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LSi1;->e:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v5

    iget-object v0, p0, LSi1;->a:Ljava/lang/String;

    iget-object v1, p0, LSi1;->b:LF92;

    iget v2, p0, LSi1;->c:F

    iget-object v3, p0, LSi1;->d:Lh11;

    invoke-static/range {v0 .. v5}, LVi1;->b(Ljava/lang/String;LF92;FLh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
