.class public final Llb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lh11;

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lh11;I)V
    .locals 0

    iput-object p1, p0, Llb2;->i:Lh11;

    iput p2, p0, Llb2;->j:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Llb2;->j:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result p2

    iget-object v0, p0, Llb2;->i:Lh11;

    invoke-static {v0, p1, p2}, Lvb2;->n(Lh11;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
