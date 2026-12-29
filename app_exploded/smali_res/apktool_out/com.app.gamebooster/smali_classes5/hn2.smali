.class public final Lhn2;
.super LA;
.source "SourceFile"


# instance fields
.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Landroidx/media3/common/util/ParsableByteArray;

.field public e:I

.field public f:Z

.field public g:Z

.field public h:I


# direct methods
.method public constructor <init>(LYc2;)V
    .locals 1

    const/16 v0, 0x8

    invoke-direct {p0, p1, v0}, LA;-><init>(Ljava/lang/Object;I)V

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v0, Lfk0;->h:[B

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p1, p0, Lhn2;->c:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v0, 0x4

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lhn2;->d:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method
