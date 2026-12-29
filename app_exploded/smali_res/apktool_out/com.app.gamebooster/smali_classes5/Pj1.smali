.class public final LPj1;
.super Landroid/telephony/TelephonyManager$CellInfoCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:[Ljava/util/List;

.field public final synthetic b:[Z


# direct methods
.method public constructor <init>([Ljava/util/List;[Z)V
    .locals 0

    iput-object p1, p0, LPj1;->a:[Ljava/util/List;

    iput-object p2, p0, LPj1;->b:[Z

    invoke-direct {p0}, Landroid/telephony/TelephonyManager$CellInfoCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCellInfo(Ljava/util/List;)V
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object p1, p0, LPj1;->a:[Ljava/util/List;

    const/4 v1, 0x0

    aput-object v0, p1, v1

    iget-object p1, p0, LPj1;->b:[Z

    const/4 v0, 0x1

    aput-boolean v0, p1, v1

    return-void
.end method
