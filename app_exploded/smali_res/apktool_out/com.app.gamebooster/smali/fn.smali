.class public final synthetic Lfn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lh11;

.field public final synthetic c:LF92;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:LW62;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfn;->a:Ljava/lang/String;

    iput-object p2, p0, Lfn;->b:Lh11;

    iput-object p3, p0, Lfn;->c:LF92;

    iput-object p4, p0, Lfn;->d:Lkotlin/jvm/functions/Function1;

    iput p5, p0, Lfn;->e:I

    iput-boolean p6, p0, Lfn;->f:Z

    iput p7, p0, Lfn;->g:I

    iput p8, p0, Lfn;->h:I

    iput-object p9, p0, Lfn;->i:LW62;

    iput p10, p0, Lfn;->j:I

    iput p11, p0, Lfn;->k:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v9, p1

    check-cast v9, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lfn;->j:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v10

    iget-object v0, p0, Lfn;->a:Ljava/lang/String;

    iget-object v1, p0, Lfn;->b:Lh11;

    iget-object v2, p0, Lfn;->c:LF92;

    iget-object v3, p0, Lfn;->d:Lkotlin/jvm/functions/Function1;

    iget v4, p0, Lfn;->e:I

    iget-boolean v5, p0, Lfn;->f:Z

    iget v6, p0, Lfn;->g:I

    iget v7, p0, Lfn;->h:I

    iget-object v8, p0, Lfn;->i:LW62;

    iget v11, p0, Lfn;->k:I

    invoke-static/range {v0 .. v11}, LUv2;->c(Ljava/lang/String;Lh11;LF92;Lkotlin/jvm/functions/Function1;IZIILW62;LXB;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
