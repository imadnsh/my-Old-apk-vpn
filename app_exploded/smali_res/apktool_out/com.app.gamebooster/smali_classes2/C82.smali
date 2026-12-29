.class public final LC82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD82;


# static fields
.field public static final a:LC82;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LC82;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LC82;->a:LC82;

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    const/high16 v0, 0x7fc00000    # Float.NaN

    return v0
.end method

.method public final b()J
    .locals 2

    sget v0, Lzz;->h:I

    sget-wide v0, Lzz;->g:J

    return-wide v0
.end method

.method public final c()LRq;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
