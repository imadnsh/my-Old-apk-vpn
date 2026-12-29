.class public final LKe2;
.super LIe2;
.source "SourceFile"


# instance fields
.field public final d:Lxn1;


# direct methods
.method public constructor <init>(Lxn1;)V
    .locals 0

    invoke-direct {p0}, LIe2;-><init>()V

    iput-object p1, p0, LKe2;->d:Lxn1;

    return-void
.end method


# virtual methods
.method public final next()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LIe2;->c:I

    add-int/lit8 v1, v0, 0x2

    iput v1, p0, LIe2;->c:I

    new-instance v1, Lz31;

    iget-object v2, p0, LIe2;->a:[Ljava/lang/Object;

    aget-object v3, v2, v0

    add-int/lit8 v0, v0, 0x1

    aget-object v0, v2, v0

    iget-object v2, p0, LKe2;->d:Lxn1;

    invoke-direct {v1, v2, v3, v0}, Lz31;-><init>(Lxn1;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method
