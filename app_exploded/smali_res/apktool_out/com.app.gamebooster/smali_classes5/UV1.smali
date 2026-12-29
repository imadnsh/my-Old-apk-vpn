.class public final LUV1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Leo1;

.field public final synthetic j:I

.field public final synthetic k:I

.field public final synthetic l:Leo1;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public constructor <init>(Leo1;IILeo1;II)V
    .locals 0

    iput-object p1, p0, LUV1;->i:Leo1;

    iput p2, p0, LUV1;->j:I

    iput p3, p0, LUV1;->k:I

    iput-object p4, p0, LUV1;->l:Leo1;

    iput p5, p0, LUV1;->m:I

    iput p6, p0, LUV1;->n:I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Ldo1;

    iget v0, p0, LUV1;->j:I

    iget v1, p0, LUV1;->k:I

    iget-object v2, p0, LUV1;->i:Leo1;

    invoke-static {p1, v2, v0, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    iget v0, p0, LUV1;->m:I

    iget v1, p0, LUV1;->n:I

    iget-object v2, p0, LUV1;->l:Leo1;

    invoke-static {p1, v2, v0, v1}, Ldo1;->q(Ldo1;Leo1;II)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
