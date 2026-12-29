.class public final synthetic Lhn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lh11;

.field public final synthetic c:LF92;

.field public final synthetic d:I

.field public final synthetic e:Z

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lh11;LF92;IZIII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhn;->a:Ljava/lang/String;

    iput-object p2, p0, Lhn;->b:Lh11;

    iput-object p3, p0, Lhn;->c:LF92;

    iput p4, p0, Lhn;->d:I

    iput-boolean p5, p0, Lhn;->e:Z

    iput p6, p0, Lhn;->f:I

    iput p7, p0, Lhn;->g:I

    iput p8, p0, Lhn;->h:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p0, Lhn;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v8

    iget-object v0, p0, Lhn;->a:Ljava/lang/String;

    iget-object v1, p0, Lhn;->b:Lh11;

    iget-object v2, p0, Lhn;->c:LF92;

    iget v3, p0, Lhn;->d:I

    iget-boolean v4, p0, Lhn;->e:Z

    iget v5, p0, Lhn;->f:I

    iget v6, p0, Lhn;->g:I

    invoke-static/range {v0 .. v8}, LUv2;->d(Ljava/lang/String;Lh11;LF92;IZIILXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
