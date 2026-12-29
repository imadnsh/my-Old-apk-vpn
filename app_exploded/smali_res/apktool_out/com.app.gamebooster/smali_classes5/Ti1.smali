.class public final synthetic LTi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lh11;

.field public final synthetic b:Lvj1;

.field public final synthetic c:Lnj1;

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:F

.field public final synthetic h:Z

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTi1;->a:Lh11;

    iput-object p2, p0, LTi1;->b:Lvj1;

    iput-object p3, p0, LTi1;->c:Lnj1;

    iput p4, p0, LTi1;->d:I

    iput p5, p0, LTi1;->e:F

    iput-object p6, p0, LTi1;->f:Ljava/lang/String;

    iput p7, p0, LTi1;->g:F

    iput-boolean p8, p0, LTi1;->h:Z

    iput p9, p0, LTi1;->i:I

    iput p10, p0, LTi1;->j:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    move-object v8, p1

    check-cast v8, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, LTi1;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v9

    iget-object v0, p0, LTi1;->a:Lh11;

    iget-object v1, p0, LTi1;->b:Lvj1;

    iget-object v2, p0, LTi1;->c:Lnj1;

    iget v3, p0, LTi1;->d:I

    iget v4, p0, LTi1;->e:F

    iget-object v5, p0, LTi1;->f:Ljava/lang/String;

    iget v6, p0, LTi1;->g:F

    iget-boolean v7, p0, LTi1;->h:Z

    iget v10, p0, LTi1;->j:I

    invoke-static/range {v0 .. v10}, LVi1;->a(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZLXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
