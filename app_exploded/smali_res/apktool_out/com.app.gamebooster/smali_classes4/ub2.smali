.class public final Lub2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    iput p1, p0, Lub2;->i:I

    iput p2, p0, Lub2;->j:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lzb2;

    iget v1, p0, Lub2;->j:I

    const/4 v2, 0x0

    iget v3, p0, Lub2;->i:I

    invoke-direct {v0, v3, v1, v2}, Lzb2;-><init>(IIZ)V

    return-object v0
.end method
