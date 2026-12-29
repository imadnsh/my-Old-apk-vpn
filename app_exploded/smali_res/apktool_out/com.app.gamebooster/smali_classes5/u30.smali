.class public final synthetic Lu30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Lh11;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(ILkotlin/jvm/functions/Function1;IILh11;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lu30;->a:I

    iput-object p2, p0, Lu30;->b:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lu30;->c:I

    iput p4, p0, Lu30;->d:I

    iput-object p5, p0, Lu30;->e:Lh11;

    iput p6, p0, Lu30;->f:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v5, p1

    check-cast v5, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lu30;->f:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v6

    iget v0, p0, Lu30;->a:I

    iget-object v1, p0, Lu30;->b:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lu30;->c:I

    iget v3, p0, Lu30;->d:I

    iget-object v4, p0, Lu30;->e:Lh11;

    invoke-static/range {v0 .. v6}, Luh0;->b(ILkotlin/jvm/functions/Function1;IILh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
