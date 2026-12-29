.class public final Lm00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lrr;


# static fields
.field public static final a:Lm00;

.field public static final b:LbJ0;

.field public static final c:LdR;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lm00;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lm00;->a:Lm00;

    sget-object v0, LbJ0;->a:LbJ0;

    sput-object v0, Lm00;->b:LbJ0;

    new-instance v0, LdR;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v1}, LdR;-><init>(FF)V

    sput-object v0, Lm00;->c:LdR;

    return-void
.end method


# virtual methods
.method public final b()J
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    return-wide v0
.end method

.method public final getDensity()LcR;
    .locals 1

    sget-object v0, Lm00;->c:LdR;

    return-object v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    sget-object v0, Lm00;->b:LbJ0;

    return-object v0
.end method
